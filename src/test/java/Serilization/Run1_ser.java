package Serilization;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

 class NFSGame implements Serializable {
	String name;
	int level;
	long score;
	int life;

	public NFSGame(String name, int level, long score, int life) {
		super(); // constructor
		this.name = name;
		this.level = level;
		this.score = score;
		this.life = life;
	}
}
public class Run1_ser{
	
    public static void main(String[] args) throws Throwable {
    	NFSGame userobj = new NFSGame("megha",10,2000,2);
		FileOutputStream fileout = new FileOutputStream("./f.txt");
		
		ObjectOutputStream objout = new ObjectOutputStream(fileout);
		objout.writeObject(userobj);
		System.out.println("====END=====");
	}
    	 
    	 
     }