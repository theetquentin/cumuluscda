package exercice2;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Point;
import java.util.concurrent.TimeUnit;

import graphicLayer.GRect;
import graphicLayer.GSpace;
import stree.parser.SNode;
import stree.parser.SParser;

public class Exercice2_1_0 {
    GSpace space = new GSpace("Exercice 2_1", new Dimension(200, 100));
    GRect robi = new GRect();
    //Exo 2_1         space setColor black   robi setColor yellow
    String script = "(space setColor white) (robi setColor red) (robi translate 10 0) (space sleep 100) (robi translate 0 10) (space sleep 100) (robi translate -10 0) (space sleep 100) (robi translate 0 -10)";

    public Exercice2_1_0() {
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
        String command = expr.get(0).contents();
        switch (command) {
            case "space":
                handleSpaceCommand(expr);
                break;
            case "robi":
                handleRobiCommand(expr);
                break;
            default:
                break;
        }
    }

    private void handleSpaceCommand(SNode expr) {
        String subCommand = expr.get(1).contents();
        switch (subCommand) {
            case "setColor":
                Color color = getColor(expr.get(2).contents());
                space.setColor(color);
                break;
            case "sleep":
                int duration = Integer.parseInt(expr.get(2).contents());
                try {
                    TimeUnit.MILLISECONDS.sleep(duration);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                break;
            default:
                break;
        }
    }

    private void handleRobiCommand(SNode expr) {
        String subCommand = expr.get(1).contents();
        switch (subCommand) {
            case "setColor":
                Color color = getColor(expr.get(2).contents());
                robi.setColor(color);
                break;
            case "translate":
                int x = Integer.parseInt(expr.get(2).contents());
                int y = Integer.parseInt(expr.get(3).contents());
                Point translation = new Point(x, y);
                robi.translate(translation);
                break;
            default:
                break;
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
        new Exercice2_1_0();
    }
}
