package ca.utoronto.utm.assignment2.paint;
import javafx.scene.canvas.GraphicsContext;
/**
 * Interface for all drawable objects, makes PaintModel flexible
 *
 * @author Allan Chen
 */
public interface Drawable {
        void draw(GraphicsContext g);
}
