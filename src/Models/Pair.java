package Models;

public class Pair<T1,T2> {
    private T1 object1 ;
    private T2 object2 ;
    public Pair(){}
    public Pair(T1 object1 , T2 object2 ){
        this.object2 = object2 ;
        this.object1 = object1 ;
    }

    public T1 getObject1() {
        return object1;
    }

    public T2 getObject2() {
        return object2;
    }
}
