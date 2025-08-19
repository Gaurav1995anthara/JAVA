package sele;

public interface WebDriver extends SearchContext{
	
	public void get(String url);
	public  String getCurrentUrl();
	public String getTitle();
	
	

}
