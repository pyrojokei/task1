//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        double amount = 8_356.87;

        int mile;
        if (amount == (int) amount) {
            mile = (int) Math.round(amount) / 20;
        } else {
            mile = (int) (amount / 20);
        }

        boolean bonus = amount > 20;

        System.out.println("Вам начислено: " + mile + " миль");
    }
}