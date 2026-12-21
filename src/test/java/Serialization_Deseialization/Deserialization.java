package Serialization_Deseialization;
import java.io.FileInputStream;
import java.io.ObjectInputStream;

import org.testng.annotations.Test;

public class Deserialization {
	@Test
	public void test() throws Throwable {
		FileInputStream fis = new FileInputStream("./f.txt");
		ObjectInputStream ois=new ObjectInputStream(fis);
		Serialization userobj = (Serialization)ois.readObject();

		System.out.println(userobj.name);
		System.out.println(userobj.level);
		System.out.println(userobj.score);
		System.out.println(userobj.life);
		
		
	
	}
	

}
