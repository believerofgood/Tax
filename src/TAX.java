import java.util.Scanner;
public class TAX {
    public static void main(String[] args) {
        int itemPrice;
        double Tax = 0.02;
        double ShippingCost = 0;

        Scanner in = new Scanner(System.in);

        System.out.println("Enter price of item");
        itemPrice = in.nextInt();

        if (itemPrice >= 100)
        {
            ShippingCost = 0;
            System.out.println("Shipping Cost is $" + ShippingCost);

        }
        else {
            ShippingCost = itemPrice * Tax;
            System.out.println("Shipping Cost is " + ShippingCost);
        }

    }
}

