package jdbc;

public class helperclass {
	private static String url="jdbc:postgresql://localhost:5432/";
	private static String user="postgres";
	private static String password="root";
	public static String getUrl() {
		return url;
	}
	public static void setUrl(String url) {
		helperclass.url = url;
	}
	public static String getUser() {
		return user;
	}
	public static void setUser(String user) {
		helperclass.user = user;
	}
	public static String getPassword() {
		return password;
	}
	public static void setPassword(String password) {
		helperclass.password = password;
	}
	

}
