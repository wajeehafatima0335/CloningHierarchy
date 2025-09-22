
package CloningHierarchy;
import java.util.*;
public class Int implements Cloneable {
    protected int i;

    public Int(int i){
        this.i = i;
    }
    public Object clone()
        throws CloneNotSupportedException{
        return super.clone();
    }
    public void increment(){
        i++;
    }
    public String toString(){
        return "Int(i= " + i + ")";
    }

}
