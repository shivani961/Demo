package testNgParameters;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderEx {
	@Test(dataProvider = "LoginData")
	public void testLogin(String username, String password) {
		System.out.println("Username: "+ username + ",Password:"+ password);
		
	}
	@DataProvider(name ="LoginData")
	public Object[][] loginDataProvider(){
		return new Object[][] {
			{"user1","pass1"},
			{"user2","pass2"},
			{"user3","pass3"}
			};
		}
	}


