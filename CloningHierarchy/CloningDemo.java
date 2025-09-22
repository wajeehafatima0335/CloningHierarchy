
package CloningHierarchy;

import java.util.ArrayList;

public class CloningDemo {
    public static void main(String[] args) {

        //Q1 Demo hierarchy Cloning
        Int2 x = new Int2(10);
        try {
            Int2 xClone = (Int2) x.clone();   //shallow clone, copies i and x
            System.out.println("x= " + x + "xClone= " + xClone);
        } catch (CloneNotSupportedException e){
            System.out.println("cloned failed for x:" + e.getMessage());
        }


        //Anything inherited is cloneable (no override is needed in Int3)
        Int3 x3 = new Int3(10);
        try {
            Int3 x3Clone = (Int3) x3.clone(); // works via Int 2 clone --> object clone
            System.out.println("x3= " + x3 + " x3Clone= " + x3Clone);
        } catch (CloneNotSupportedException e){
            System.out.println(" clone failed for x3:" + e.getMessage());
        }


        // ArrayList shallow clone demo
        ArrayList<Int2> v = new ArrayList<>(10);
        for (int i = 0; i < 10; i++) {
            v.add(new Int2(i));
        }
        try {
            ArrayList<Int2> v2 = (ArrayList<Int2>) v.clone(); // Shallow: list cloned, but elements share references
            //now clone each element for deep copy effect
            for (int i = 0; i < v2.size(); i++) {
                v2.set(i, (Int2) v.get(i).clone()); // Deep: clone each Int2 element
            }
                // Increment all v2's elements (should not affect v now)
                for (Int2 e : v2) {  // Enhanced for-loop (for Q4)
                    e.increment();
                }
                System.out.println("v's elements: " + v);
                System.out.println("v2's elements: " + v2);
        } catch (CloneNotSupportedException e){
            System.out.println("clone failed in list:" + e.getMessage());
        }
    }
}
