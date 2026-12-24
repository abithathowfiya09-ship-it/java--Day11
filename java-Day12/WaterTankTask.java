import java.util.Scanner;
class WaterTankTask {
    static int calculateRefill(int water, int refill) {
        water = water + refill;
        if (water > 100) {
            water = 100;
        }
        return water;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int water = sc.nextInt();
        int days = sc.nextInt();
        int consumption = sc.nextInt();
        int threshold = sc.nextInt();
        int refill = sc.nextInt();
        int count = 0;
        for (int i = 1; i <= days; i++) {
            water = water - consumption;
            if (water < 0) {
                water = 0;
            }
            if (water <= threshold) {
                water = calculateRefill(water, refill);
                count++;
            }
        }
        System.out.println(water);
        System.out.println(count);
        sc.close();
    }
}