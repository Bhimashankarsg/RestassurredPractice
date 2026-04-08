package Serilization;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class RunToDeserilization {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
       FileInputStream input = new FileInputStream("./f.txt");
       ObjectInputStream objin = new ObjectInputStream(input);
      // Run1_ser userobj = (Run1_ser)objin.readObject();
       NFSGame userobj = (NFSGame)objin.readObject();
     System.out.println(userobj.name);
       System.out.println(userobj.level);
       System.out.println(userobj.score);
       System.out.println(userobj.life);
	}

}
