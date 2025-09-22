

package CloningHierarchy;
public class Int2 extends Int  {
    protected int x;

    public Int2(int val) {
        super(val);
        this.x = val; // initialize x to the same value as i for demo
    }

    public Object clone()
            throws CloneNotSupportedException {
        Int2 cloned = (Int2)
                super.clone();
        cloned.x = x;  //explicitly copy the new primitive field
        return cloned;
    }

    public String toString() {
        return "Int2(i= " + i + ", x= " + x + ")";
    }
    //inherited increments() from Int affects only i
}