package com.rand.dna;

import javafx.application.Application;
import javafx.geometry.Point3D;
import javafx.scene.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
import javafx.scene.shape.Cylinder;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;

public class Dna3DViewer extends Application {

    private static String sequence = "ATGCATGCATGCATGC";
    private double anchorX, anchorY;
    private double anchorAngleX = 0;
    private double anchorAngleY = 0;
    private final Rotate rotateX = new Rotate(0, Rotate.X_AXIS);
    private final Rotate rotateY = new Rotate(0, Rotate.Y_AXIS);

    public static void setSequence(String seq) {
        sequence = seq;
    }

    @Override
    public void start(Stage stage) {
        Group root = new Group();
        root.getTransforms().addAll(rotateX, rotateY);

        buildSpiralHelix(root, sequence);

        PerspectiveCamera camera = new PerspectiveCamera(true);
        camera.setTranslateZ(-300);
        camera.setNearClip(0.1);
        camera.setFarClip(10000.0);

        SubScene scene3d = new SubScene(root, 1000, 700, true, SceneAntialiasing.BALANCED);
        scene3d.setFill(Color.LIGHTGRAY);
        scene3d.setCamera(camera);

        Group sceneRoot = new Group(scene3d);
        Scene scene = new Scene(sceneRoot, 1000, 700, true);

        // Scroll zoom
        scene.setOnScroll(e -> camera.setTranslateZ(camera.getTranslateZ() + e.getDeltaY() * 0.5));

        // Mouse drag rotation
        scene.setOnMousePressed(this::onMousePressed);
        scene.setOnMouseDragged(this::onMouseDragged);

        stage.setTitle("DNA 3D Viewer (Spiral)");
        stage.setScene(scene);
        stage.show();
    }

    private void buildSpiralHelix(Group root, String seq) {
        double radius = 50;
        double pitch = 5;
        double angleStep = 36;

        Point3D[] strand1 = new Point3D[seq.length()];
        Point3D[] strand2 = new Point3D[seq.length()];

        for (int i = 0; i < seq.length(); i++) {
            char base = seq.charAt(i);
            double angle = Math.toRadians(i * angleStep);
            double y = i * pitch;

            double x = radius * Math.cos(angle);
            double z = radius * Math.sin(angle);

            Box baseBox = new Box(4, 4, 2);
            baseBox.setTranslateX(x);
            baseBox.setTranslateY(y);
            baseBox.setTranslateZ(z);
            baseBox.setMaterial(new PhongMaterial(colorForBase(base)));
            root.getChildren().add(baseBox);

            char comp = complement(base);
            double x2 = -x;
            double z2 = -z;

            Box compBox = new Box(4, 4, 2);
            compBox.setTranslateX(x2);
            compBox.setTranslateY(y);
            compBox.setTranslateZ(z2);
            compBox.setMaterial(new PhongMaterial(colorForBase(comp)));
            root.getChildren().add(compBox);

            strand1[i] = new Point3D(x, y, z);
            strand2[i] = new Point3D(x2, y, z2);

            // Add cross-strand hydrogen bond
            Cylinder cross = connectPoints(strand1[i], strand2[i], 1, Color.LIGHTGRAY);
            root.getChildren().add(cross);
        }

        // Connect consecutive bases in both strands
        for (int i = 0; i < seq.length() - 1; i++) {
            Cylinder link1 = connectPoints(strand1[i], strand1[i + 1], 1, Color.DARKGRAY);
            Cylinder link2 = connectPoints(strand2[i], strand2[i + 1], 1, Color.DARKGRAY);
            root.getChildren().addAll(link1, link2);
        }
    }

    private Cylinder connectPoints(Point3D p1, Point3D p2, double radius, Color color) {
        Point3D diff = p2.subtract(p1);
        double height = diff.magnitude();

        Point3D mid = p1.midpoint(p2);

        Cylinder cylinder = new Cylinder(radius, height);
        cylinder.setMaterial(new PhongMaterial(color));
        cylinder.setTranslateX(mid.getX());
        cylinder.setTranslateY(mid.getY());
        cylinder.setTranslateZ(mid.getZ());

        Point3D yAxis = new Point3D(0, 1, 0);
        Point3D axisOfRotation = yAxis.crossProduct(diff);
        double angle = Math.toDegrees(Math.acos(yAxis.normalize().dotProduct(diff.normalize())));
        if (!axisOfRotation.equals(Point3D.ZERO)) {
            Rotate rotate = new Rotate(angle, axisOfRotation);
            cylinder.getTransforms().add(rotate);
        }

        return cylinder;
    }


    /**
     * Builds a spiral helix representation of the DNA sequence.
     * Each base is represented as a colored box in a spiral formation.
   *
   * @param root The root group to which the DNA structure will be added.
   * @param seq  The DNA sequence to visualize.
   */

//    private void buildSpiralHelix(Group root, String seq) {
//        double radius = 50;
//        double pitch = 5; // vertical distance per base
//        double angleStep = 36; // degrees per base (~10 bases per turn)
//
//        for (int i = 0; i < seq.length(); i++) {
//            char base = seq.charAt(i);
//            double angle = Math.toRadians(i * angleStep);
//            double y = i * pitch;
//
//            double x = radius * Math.cos(angle);
//            double z = radius * Math.sin(angle);
//
//            Box baseBox = new Box(4, 4, 2);
//            baseBox.setTranslateX(x);
//            baseBox.setTranslateY(y);
//            baseBox.setTranslateZ(z);
//            baseBox.setMaterial(new PhongMaterial(colorForBase(base)));
//            root.getChildren().add(baseBox);
//
//            char comp = complement(base);
//            Box compBox = new Box(4, 4, 2);
//            compBox.setTranslateX(-x);
//            compBox.setTranslateY(y);
//            compBox.setTranslateZ(-z);
//            compBox.setMaterial(new PhongMaterial(colorForBase(comp)));
//            root.getChildren().add(compBox);
//        }
//    }

  private Color colorForBase(char b) {
      switch (b) {
          case 'A': return Color.GREEN;
            case 'T': return Color.RED;
            case 'G': return Color.GOLD;
            case 'C': return Color.BLUE;
            default:  return Color.GRAY;
        }
    }

    private char complement(char b) {
        switch (b) {
            case 'A': return 'T';
            case 'T': return 'A';
            case 'G': return 'C';
            case 'C': return 'G';
            default:  return 'N';
        }
    }

    private void onMousePressed(MouseEvent event) {
        anchorX = event.getSceneX();
        anchorY = event.getSceneY();
        anchorAngleX = rotateX.getAngle();
        anchorAngleY = rotateY.getAngle();
    }

    private void onMouseDragged(MouseEvent event) {
        rotateX.setAngle(anchorAngleX - (anchorY - event.getSceneY()));
        rotateY.setAngle(anchorAngleY + (anchorX - event.getSceneX()));
    }

    public static void main(String[] args) {
        launch(args);
    }
}
