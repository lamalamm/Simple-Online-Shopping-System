import java.util.Scanner;

public class onlineShopping {
      public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
            System.out.println("*************** ONLINE SHOP ***************");
            System.out.println("\n1. View Products");
            System.out.println("2. Buy Products");
            System.out.println("3. Calculate Total");
            System.out.println("4. Print Invoice");
            System.out.println("0. Exit"); 
                int option ;
                int prq1 = 0, prq2 = 0, prq3 = 0, prq4 = 0;
                double discount, subTotal = 0, finalPrice, vat , finalTotal;
                 do {
                     System.out.print("\nEnter your option : ");
                     option=input.nextInt();
                     System.out.println(); 
                    switch (option){ 
                    case 1://show products
                        displayProducts();
                        break; 
                    case 2: //buying product
                    {
                         int productNumber , quantity; 
                         while (true) {
                         System.out.print("Enter product number: ");
                         productNumber = input.nextInt(); 
                         if (productNumber == 0) {
                         break;
                         }
                         if (productNumber < 1 || productNumber > 4) {
                         System.out.println("Invalid product number try again.\n");
                           } else {
                         System.out.print("Enter quantity: ");
                         quantity = input.nextInt();
                         if (quantity  > 0){
                            System.out.println(quantity + " " + getProductName(productNumber) + " added.");
                            subTotal += quantity * getPrice(productNumber);
                              System.out.println();
                              switch (productNumber) {
                                case 1: prq1 += quantity; break;
                                case 2: prq2 += quantity; break;
                                case 3: prq3 += quantity; break;
                                case 4: prq4 += quantity; break;
                                }
                          } else 
                              System.out.println("Quantity must be greater than 0\n");
                             }
                            } 
                          }break;
                    case 3: //calculating 
                    {
                        if(subTotal == 0){
                                System.out.println("no product added");
                    }else{
                        discount = calculateDiscount(subTotal);
                        finalPrice = subTotal - discount;
                        vat = finalPrice * 0.15;
                        finalTotal = calculateTotal(subTotal);
                        printTotal(subTotal,discount, finalPrice, vat, finalTotal);
                    }
                    }break;
                    case 4://invoice
                    {
                        if(subTotal == 0){
                            System.out.println("no product added.");
                        }else {
                        discount = calculateDiscount(subTotal);
                        finalPrice = subTotal - discount;
                        vat = finalPrice * 0.15;
                        finalTotal = calculateTotal(subTotal);
                        printInvoice(prq1, prq2, prq3, prq4 , discount, vat, subTotal, finalTotal);
                        }
                        } break;
                    case 0://exit
                         System.out.println("Thank you for shopping with us ^^");
                         System.out.println("Goodbye !");
                         break;
                    default:
                         System.out.println("Invalid option!") ;
                         break;
                  }
                } while (option !=0);
        } 
    public static void displayProducts() {
    System.out.println("************** PRODUCTS **************");
    System.out.printf("1. %s - %.1f S.R.\n",getProductName(1),getPrice(1));
    System.out.printf("2. %s - %.1f S.R.\n",getProductName(2),getPrice(2));
    System.out.printf("3. %s - %.1f S.R.\n",getProductName(3),getPrice(3));
    System.out.printf("4. %s - %.1f S.R.\n",getProductName(4),getPrice(4));
    }
    public static  double getPrice(int product){
       switch(product){
           case 1: return 150.0;
           case 2: return 120.0;
           case 3: return 60.0;
           case 4: return 25.0;
           default : return 0.0;
       }
    }  
    public static String getProductName(int product){
        switch(product){
           case 1: return "Headphones";
           case 2: return "Keyboard";
           case 3: return "Mouse";
           case 4: return "USB Cable";
           default : return "No product";
        }
    }
    public static double calculateDiscount(double subtotal){
        if (subtotal>=200)
           return subtotal * 0.10;
       return subtotal * 0;
    }
    public static double calculateTotal(double subTotal){
        double discount = calculateDiscount(subTotal);
        double afterDis = subTotal - discount;
        double vat = afterDis * 0.15;
        return afterDis + vat;
    } 
    public static void printTotal(double subtotal,double discount,double finalPrice,double vat ,double finalTotal){
                    System.out.println("*************** ORDER TOTAL ***************");
                    System.out.printf("Subtotal :\t%.2f S.R.%n", subtotal);
                    System.out.printf("Discount(%%10) :\t%.2f S.R.%n", discount);
                    System.out.printf("After discont :\t%.2f S.R.%n",finalPrice);
                    System.out.printf("Vat(%%15) :\t %.2f S.R.%n", vat);
                    System.out.println("*******************************************");
                    System.out.printf("Total :\t\t%.2f S.R.%n",finalTotal); 
    } 
    public static void printInvoice( int prq1,int prq2,int prq3, int prq4 ,double discount,double vat
                ,double subtotal,double finaltotal ){
            System.out.println("*************** INVOICE ***************");
            if(prq1>0){
                System.out.printf("%s\t%d\t%.2f\n",getProductName(1),prq1,(prq1 * getPrice(1)));
                 }
                if(prq2>0){ 
                    System.out.printf("%s\t%d\t%.2f\n",getProductName(2), prq2,(prq2 * getPrice(2)));
                }
                if(prq3>0){
                    System.out.printf("%s\t\t%d\t%.2f\n",getProductName(3), prq3,(prq3 * getPrice(3)));  
                }
                if(prq4>0){
                System.out.printf("%s\t%d\t%.2f\n",getProductName(4), prq4,(prq4 * getPrice(4)));
                }
                    System.out.printf("Subtotal:\t\t%.2f%n", subtotal);
                    System.out.printf("Discount:\t\t%.2f%n", discount);
                    System.out.printf("VAT:\t\t\t%.2f%n", vat);
                    System.out.println("--------------------------------");
                    System.out.printf("TOTAL:\t\t\t%.2f%n",finaltotal);
                    System.out.println("Thank you for shopping!");
}
}
