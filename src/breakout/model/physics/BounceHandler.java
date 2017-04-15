package breakout.model.physics;

/**
 * An interface
 * @author Ste
 *
 * @param <X>
 */
public interface BounceHandler<X extends GameObject> {

    void computeBounce(final X who ,final GameObject which);
    
}
