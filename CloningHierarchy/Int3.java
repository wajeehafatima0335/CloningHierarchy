
package CloningHierarchy;

public class Int3 extends Int2 {
    private int j;

    public Int3(int val){
        super(val);
        this.j = val * 2;   //demo: initialize j differently
    }
    // NO clone() override needed! Object.clone() (via super)
    // bit-copies all fields, including primitives i, x, j.
    public String toString(){
        return "Int3(i= " + i + ", x= "  + x + ", j= " + j + ")"; //Access x via super since private
    }
    //inherits increment() from Int affects only i
}
