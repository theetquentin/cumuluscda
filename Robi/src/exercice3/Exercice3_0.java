package exercice3;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Point;
import java.util.concurrent.TimeUnit;

import graphicLayer.GRect;
import graphicLayer.GSpace;
import stree.parser.SNode;
import stree.parser.SParser;

public class Exercice3_0 {
    static GSpace space = new GSpace("Exercice 3", new Dimension(200, 100));
    static GRect robi = new GRect();
    String script = "(space setColor white) (robi setColor red) (robi translate 10 0) (space sleep 100) (robi translate 0 10) (space sleep 100) (robi translate -10 0) (space sleep 100) (robi translate 0 -10)";

    public Exercice3_0() {
        space.addElement(robi);
        space.open();
        this.runScript();
    }

    private void runScript() {
        SParser<SNode> parser = new SParser<>();
        try {
            for (SNode node : parser.parse(script)) {
                this.run(node);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void run(SNode expr) {
        Command cmd = getCommandFromExpr(expr);
        if (cmd == null)
            throw new Error("unable to get command for: " + expr);
        cmd.run();
    }

    private Command getCommandFromExpr(SNode expr) {
        String keyword = expr.get(0).contents();
        switch (keyword) {
            case "space":
                return getSpaceCommand(expr);
            case "robi":
                return getRobiCommand(expr);
            default:
                return null;
        }
    }

    private Command getSpaceCommand(SNode expr) {
        String subCommand = expr.get(1).contents();
        switch (subCommand) {
            case "setColor":
                Color color = getColor(expr.get(2).contents());
                return new SpaceChangeColor(color);
            case "sleep":
                int duration = Integer.parseInt(expr.get(2).contents());
                return new SpaceSleep(duration);
            default:
                return null;
        }
    }

    private Command getRobiCommand(SNode expr) {
        String subCommand = expr.get(1).contents();
        switch (subCommand) {
            case "setColor":
                Color color = getColor(expr.get(2).contents());
                return new RobiChangeColor(color);
            case "translate":
                int x = Integer.parseInt(expr.get(2).contents());
                int y = Integer.parseInt(expr.get(3).contents());
                return new RobiTranslate(x, y);
            default:
                return null;
        }
    }

    private Color getColor(String colorName) {
        switch (colorName) {
            case "black":
                return Color.black;
            case "blue":
                return Color.blue;
            case "cyan":
                return Color.cyan;
            case "darkGray":
                return Color.darkGray;
            case "gray":
                return Color.gray;
            case "green":
                return Color.green;
            case "lightGray":
                return Color.lightGray;
            case "magenta":
                return Color.magenta;
            case "orange":
                return Color.orange;
            case "pink":
                return Color.pink;
            case "red":
                return Color.red;
            case "white":
                return Color.white;
            case "yellow":
                return Color.yellow;
            default:
                return null;
        }
    }

    public static void main(String[] args) {
        new Exercice3_0();
    }
}

interface Command {
    void run();
}

class SpaceChangeColor implements Command {
    private Color newColor;

    public SpaceChangeColor(Color newColor) {
        this.newColor = newColor;
    }

    @Override
    public void run() {
            Exercice3_0.space.setColor(newColor);
    }
}

class SpaceSleep implements Command {
    private int duration;

    public SpaceSleep(int duration) {
        this.duration = duration;
    }

    @Override
    public void run() {
        try {
            TimeUnit.MILLISECONDS.sleep(duration);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

class RobiChangeColor implements Command {
    private Color newColor;

    public RobiChangeColor(Color newColor) {
        this.newColor = newColor;
    }

    @Override
    public void run() {
        Exercice3_0.robi.setColor(newColor);
    }
}

class RobiTranslate implements Command {
    private int x, y;

    public RobiTranslate(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public void run() {
        Point translation = new Point(x, y);
        Exercice3_0.robi.translate(translation);
        Exercice3_0.space.repaint(); // Repaint the space after the translation
    }

}