package tk.tahri.grafino.ui;

import javafx.scene.Node;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Polyline;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.shape.StrokeLineJoin;

/**
 * Fabrique d'icônes vectorielles CEI 60848 / SFC pour la barre d'actions contextuelle ({@link ActionBar}).
 * Chaque icône est centrée dans un cadre fixe 24×24 px pour un rendu net et homogène sur tous les OS.
 */
final class ActionBarIcons {

    private static final double SIZE = 24.0;

    private ActionBarIcons() {
    }

    /** Nouvelle étape initiale (double carré CEI 60848 + petit « + »). */
    static Node newInitialStep(String colorHex) {
        Color c = Color.web(colorHex);
        Pane p = canvas();
        p.getChildren().addAll(
                strokedRect(3, 6, 14, 14, c, 1.8, 1.5),
                strokedRect(6, 9, 8, 8, c, 1.4, 0.8),
                line(17, 5, 22, 5, c, 1.8),
                line(19.5, 2.5, 19.5, 7.5, c, 1.8)
        );
        return p;
    }

    /** Insérer une transition sous une étape (trait vertical + barre transversale + « + »). */
    static Node addTransition(String colorHex) {
        Color c = Color.web(colorHex);
        Pane p = canvas();
        p.getChildren().addAll(
                line(11, 2.5, 11, 21.5, c, 1.8),
                line(4.5, 12, 17.5, 12, c, 2.6),
                line(17, 5, 22, 5, c, 1.8),
                line(19.5, 2.5, 19.5, 7.5, c, 1.8)
        );
        return p;
    }

    /** Insérer une étape sous une transition (liaison haute + carré d'étape + « + »). */
    static Node addStep(String colorHex) {
        Color c = Color.web(colorHex);
        Pane p = canvas();
        p.getChildren().addAll(
                line(11, 2.5, 11, 7.5, c, 1.8),
                strokedRect(4.5, 7.5, 13, 13, c, 1.9, 1.5),
                line(17.5, 5, 22.5, 5, c, 1.8),
                line(20, 2.5, 20, 7.5, c, 1.8)
        );
        return p;
    }

    /** Insérer un couple Transition + Étape (séquence verticale T → S). */
    static Node addTransitionStepPair(String colorHex) {
        Color c = Color.web(colorHex);
        Pane p = canvas();
        p.getChildren().addAll(
                line(12, 2, 12, 11, c, 1.8),
                line(6.5, 5.5, 17.5, 5.5, c, 2.5),
                strokedRect(6.5, 11, 11, 10.5, c, 1.9, 1.5)
        );
        return p;
    }

    /** Insérer un couple Étape + Transition (séquence verticale S → T). */
    static Node addStepTransitionPair(String colorHex) {
        Color c = Color.web(colorHex);
        Pane p = canvas();
        p.getChildren().addAll(
                line(12, 1.5, 12, 3.5, c, 1.8),
                strokedRect(6.5, 3.5, 11, 10, c, 1.9, 1.5),
                line(12, 13.5, 12, 22.5, c, 1.8),
                line(6.5, 18.5, 17.5, 18.5, c, 2.5)
        );
        return p;
    }

    /** Divergence en OU CEI 60848 : 1 branche entrante → simple barre horizontale → 2 branches. */
    static Node divergenceOr(String colorHex) {
        Color c = Color.web(colorHex);
        Pane p = canvas();
        p.getChildren().addAll(
                line(12, 2.5, 12, 10.5, c, 1.9),
                line(4.5, 10.5, 19.5, 10.5, c, 2.1),
                line(5.5, 10.5, 5.5, 21.5, c, 1.9),
                line(18.5, 10.5, 18.5, 21.5, c, 1.9)
        );
        return p;
    }

    /** Divergence en ET CEI 60848 : 1 branche entrante → double barre horizontale → 2 branches. */
    static Node divergenceAnd(String colorHex) {
        Color c = Color.web(colorHex);
        Pane p = canvas();
        p.getChildren().addAll(
                line(12, 2.5, 12, 9, c, 1.9),
                line(3.5, 9, 20.5, 9, c, 1.8),
                line(3.5, 13, 20.5, 13, c, 1.8),
                line(6, 13, 6, 21.5, c, 1.9),
                line(18, 13, 18, 21.5, c, 1.9)
        );
        return p;
    }

    /** Convergence en OU CEI 60848 : 2 branches entrantes → simple barre horizontale → 1 branche. */
    static Node convergenceOr(String colorHex) {
        Color c = Color.web(colorHex);
        Pane p = canvas();
        p.getChildren().addAll(
                line(5.5, 2.5, 5.5, 13.5, c, 1.9),
                line(18.5, 2.5, 18.5, 13.5, c, 1.9),
                line(4.5, 13.5, 19.5, 13.5, c, 2.1),
                line(12, 13.5, 12, 21.5, c, 1.9)
        );
        return p;
    }

    /** Convergence en ET CEI 60848 : 2 branches entrantes → double barre horizontale → 1 branche. */
    static Node convergenceAnd(String colorHex) {
        Color c = Color.web(colorHex);
        Pane p = canvas();
        p.getChildren().addAll(
                line(6, 2.5, 6, 11, c, 1.9),
                line(18, 2.5, 18, 11, c, 1.9),
                line(3.5, 11, 20.5, 11, c, 1.8),
                line(3.5, 15, 20.5, 15, c, 1.8),
                line(12, 15, 12, 21.5, c, 1.9)
        );
        return p;
    }

    /** Basculer le statut d'étape initiale CEI 60848 (double carré concentrique). */
    static Node toggleInitialStep(String colorHex, boolean active) {
        Color c = Color.web(colorHex);
        Pane p = canvas();
        Rectangle outer = strokedRect(3.5, 3.5, 17, 17, c, 1.9, 1.8);
        Rectangle inner = strokedRect(7, 7, 10, 10, c, 1.6, 1.0);
        if (active) {
            inner.setFill(c.deriveColor(0, 1, 1, 0.22));
        }
        p.getChildren().addAll(outer, inner);
        return p;
    }

    /** Boucle ascendante de reprise vers l'étape initiale (gouttière orthogonale + flèche ▲). */
    static Node loopBack(String colorHex) {
        Color c = Color.web(colorHex);
        Pane p = canvas();

        Polyline path = new Polyline(
                16.5, 19.5,
                7.5, 19.5,
                7.5, 5.0,
                16.5, 5.0,
                16.5, 8.0
        );
        path.setStroke(c);
        path.setStrokeWidth(1.9);
        path.setStrokeLineCap(StrokeLineCap.ROUND);
        path.setStrokeLineJoin(StrokeLineJoin.ROUND);
        path.setFill(Color.TRANSPARENT);

        Polygon upArrow = new Polygon(
                7.5, 9.0,
                4.5, 14.0,
                10.5, 14.0
        );
        upArrow.setFill(c);

        p.getChildren().addAll(path, upArrow);
        return p;
    }

    /** Aligner horizontalement plusieurs éléments sur le même axe Y. */
    static Node alignHorizontalAxis(String colorHex) {
        Color c = Color.web(colorHex);
        Pane p = canvas();

        Rectangle leftBlock = new Rectangle(5.5, 6.0, 5.0, 12.0);
        leftBlock.setArcWidth(2.0);
        leftBlock.setArcHeight(2.0);
        leftBlock.setFill(c);

        Rectangle rightBlock = new Rectangle(13.5, 8.5, 5.0, 7.0);
        rightBlock.setArcWidth(2.0);
        rightBlock.setArcHeight(2.0);
        rightBlock.setFill(c);

        p.getChildren().addAll(
                line(2.5, 12.0, 21.5, 12.0, c, 1.7),
                leftBlock,
                rightBlock
        );
        return p;
    }

    /** Ouvrir une liaison et insérer un couple Étape + Transition au milieu. */
    static Node insertOnLink(String colorHex) {
        Color c = Color.web(colorHex);
        Pane p = canvas();

        Circle ring = new Circle(12, 12, 5.4);
        ring.setFill(Color.TRANSPARENT);
        ring.setStroke(c);
        ring.setStrokeWidth(1.8);

        p.getChildren().addAll(
                line(12, 2, 12, 6.6, c, 1.8),
                line(12, 17.4, 12, 22, c, 1.8),
                ring,
                line(9.3, 12, 14.7, 12, c, 1.8),
                line(12, 9.3, 12, 14.7, c, 1.8)
        );
        return p;
    }

    private static Pane canvas() {
        Pane p = new Pane();
        p.setMinSize(SIZE, SIZE);
        p.setPrefSize(SIZE, SIZE);
        p.setMaxSize(SIZE, SIZE);
        p.setMouseTransparent(true);
        return p;
    }

    private static Line line(double x1, double y1, double x2, double y2, Color c, double width) {
        Line l = new Line(x1, y1, x2, y2);
        l.setStroke(c);
        l.setStrokeWidth(width);
        l.setStrokeLineCap(StrokeLineCap.ROUND);
        return l;
    }

    private static Rectangle strokedRect(double x, double y, double w, double h,
                                         Color c, double strokeWidth, double arc) {
        Rectangle r = new Rectangle(x, y, w, h);
        r.setFill(Color.TRANSPARENT);
        r.setStroke(c);
        r.setStrokeWidth(strokeWidth);
        r.setArcWidth(arc * 2);
        r.setArcHeight(arc * 2);
        return r;
    }
}
