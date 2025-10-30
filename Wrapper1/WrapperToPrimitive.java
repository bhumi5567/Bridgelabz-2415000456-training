public class WrapperToPrimitive {
    public static void main(String[] args) {
        Double obj = 45.67;
        double d = obj;
        int i = (int) obj.doubleValue();
        System.out.println("double: " + d);
        System.out.println("int: " + i);
    }
}

