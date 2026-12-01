//Volume of a cube
//Formula: Volume = side × side × side

import java.util.Scanner;
public class VolumeOfCube {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter side:");
        double side=sc.nextDouble();
        double volume=side*side*side;
        System.out.println("Volume:"+volume);
    }

}
