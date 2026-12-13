package com.ru.vsu.cs.cg26.hudyakov_v_a.bezierfxapp;

import com.ru.vsu.cs.cg26.hudyakov_v_a.bezier.BezierCurve;
import javafx.fxml.FXML;
import javafx.geometry.Point2D;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;

public class BezierController {
    private static final int STEPS = 1000;
    private static final int POINT_RADIUS = 4;

    @FXML
    private StackPane drawingArea;
    @FXML
    private Canvas canvas;

    private final List<Point2D> points = new ArrayList<>();

    @FXML
    private void initialize() {
        canvas.widthProperty().bind(drawingArea.widthProperty());
        canvas.heightProperty().bind(drawingArea.heightProperty());
        canvas.widthProperty().addListener((obs, oldValue, newValue) -> redraw());
        canvas.heightProperty().addListener((obs, oldValue, newValue) -> redraw());

        canvas.setOnMouseClicked(event -> {
            if (event.getButton() == MouseButton.PRIMARY) {
                points.add(new Point2D(event.getX(), event.getY()));
                redraw();
            }
        });
        redraw();
    }

    @FXML
    private void clear() {
        points.clear();
        redraw();
    }

    private void redraw() {
        GraphicsContext g = canvas.getGraphicsContext2D();
        g.setFill(Color.WHITE);
        g.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

        // Управляющая ломаная.
        g.setStroke(Color.LIGHTGRAY);
        g.setLineWidth(1);
        for (int i = 1; i < points.size(); i++) {
            Point2D a = points.get(i - 1);
            Point2D b = points.get(i);
            g.strokeLine(a.getX(), a.getY(), b.getX(), b.getY());
        }

        if (points.size() >= 2) {
            drawCurve(g);
        }

        // Управляющие точки рисуем поверх кривой.
        g.setFill(Color.DARKRED);
        for (Point2D p : points) {
            g.fillOval(p.getX() - POINT_RADIUS, p.getY() - POINT_RADIUS,
                    2 * POINT_RADIUS, 2 * POINT_RADIUS);
        }
    }

    private void drawCurve(GraphicsContext g) {
        double[] x = new double[points.size()];
        double[] y = new double[points.size()];
        for (int i = 0; i < points.size(); i++) {
            x[i] = points.get(i).getX();
            y[i] = points.get(i).getY();
        }

        g.setStroke(Color.DODGERBLUE);
        g.setLineWidth(2);
        double prevX = x[0];
        double prevY = y[0];

        for (int i = 1; i <= STEPS; i++) {
            double t = (double) i / STEPS;
            double nextX = BezierCurve.coordinate(x, t);
            double nextY = BezierCurve.coordinate(y, t);
            g.strokeLine(prevX, prevY, nextX, nextY);
            prevX = nextX;
            prevY = nextY;
        }
    }
}
