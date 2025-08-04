public class TestArrayUtils {
    public static void main(String[] args) {
        int[] randomArray = {4, 12, 9, 20, 15};
        int index = ArrayUtils.indexOfMax(randomArray);
        System.out.println("Max value index: " + index);
    }
}