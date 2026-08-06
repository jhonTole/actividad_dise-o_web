import java.util.ArrayList;
public class Sum {
    ArrayList<Integer> vector = new ArrayList<>();

    public void asignar() {
        vector.add(0);
        vector.add(4);
        vector.add(8);
        vector.add(16);

    }    
    public Integer sumarNumeros() {
        Integer total = 0;
        for (int i = 0; i < vector.size(); i++) {
            total += vector.get(i);
        }
        return total;
    }
}
