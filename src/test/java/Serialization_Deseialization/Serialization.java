package Serialization_Deseialization;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

import org.junit.experimental.theories.suppliers.TestedOn;
import org.testng.annotations.Test;

public class Serialization implements java.io.Serializable{
	String name;
	int level;
	long score;
	int life;
	 public Serialization(String name, int level,long score,int life) {
		 super();
		 this.name=name;
		 this.level=level;
		 this.score=score;
		 this.life=life;
	 }
}

class Run{
	@Test
	public void test() throws Throwable {
		Serialization userobj = new Serialization("Deepak", 10, 50000, 2);
		FileOutputStream fos =new FileOutputStream("./f.txt");
		
		ObjectOutputStream os=new ObjectOutputStream(fos);
		os.writeObject(userobj);
		System.out.println("================");
		
	
	}
}