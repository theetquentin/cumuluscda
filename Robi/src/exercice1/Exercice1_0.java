package exercice1;


import java.awt.Dimension;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;
import graphicLayer.GRect;
import graphicLayer.GSpace;

public class Exercice1_0 {
    GSpace space = new GSpace("Exercice 1", new Dimension(400, 400));
    GRect robi = new GRect();
    Timer timer;
    int step = 0;
    int destinationX;
    int destinationY;
    final int MOVE_SPEED = 4; // Vitesse de déplacement

    public Exercice1_0() {
        space.addElement(robi);
        space.open();

        timer = new Timer(20, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                moveRobiTowardsDestination();
            }
        });

        // Démarrer la première étape
        nextStep();
    }

    private void nextStep() {
        switch (step) {
            case 0: // Déplacement de Robi jusqu’au bord droit
                destinationX = space.getWidth() - robi.getWidth();
                destinationY = robi.getY();
                break;
            case 1: // Déplacement jusqu’au bord bas
                destinationX = robi.getX();
                destinationY = space.getHeight() - robi.getHeight();
                break;
            case 2: // Déplacement jusqu’au bord gauche
                destinationX = 0;
                destinationY = robi.getY();
                break;
            case 3: // Déplacement jusqu’au bord haut
                destinationX = robi.getX();
                destinationY = 0;
                break;
            case 4: // Changement de couleur de Robi avec une couleur aléatoire
                changeRobiColor();
                break;
        }
        if (step < 4) {
            timer.start();
        }
    }

    private void moveRobiTowardsDestination() {
        int currentX = robi.getX();
        int currentY = robi.getY();

        // Calculer les déplacements nécessaires pour atteindre la destination
        int deltaX = destinationX - currentX;
        int deltaY = destinationY - currentY;

        // Si la distance restante est inférieure à la vitesse de déplacement, arrêtez le timer
        if (Math.abs(deltaX) <= MOVE_SPEED && Math.abs(deltaY) <= MOVE_SPEED) {
            robi.setPosition(new Point(destinationX, destinationY));
            timer.stop();
            step++;
            nextStep(); // Passe à l'étape suivante
        } else {
            // Déplacer Robi vers la destination
            int nextX = currentX + Math.min(MOVE_SPEED, Math.max(-MOVE_SPEED, deltaX));
            int nextY = currentY + Math.min(MOVE_SPEED, Math.max(-MOVE_SPEED, deltaY));
            robi.setPosition(new Point(nextX, nextY));
        }
    }

    private void changeRobiColor() {
        java.awt.Color randomColor = getRandomColor();
        robi.setColor(randomColor);
        step++;
        nextStep(); // Passe à l'étape suivante
    }

    // Générer une couleur aléatoire
    private java.awt.Color getRandomColor() {
        java.util.Random rand = new java.util.Random();
        return new java.awt.Color(rand.nextInt(256), rand.nextInt(256), rand.nextInt(256));
    }

    public static void main(String[] args) {
        new Exercice1_0();
    }
}