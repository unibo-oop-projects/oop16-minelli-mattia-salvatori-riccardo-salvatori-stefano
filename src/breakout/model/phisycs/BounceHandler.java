package breakout.model.phisycs;

public interface BounceHandler<X extends GameObject> {

    void computeBounce(final GameObject collided);
   
}
