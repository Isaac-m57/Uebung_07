package h3;

public class Mensch 
{
	public String name = "Isaac";
	public int gebJahr = 2000;
	public int alter = 12;
	public void setName(String a) 
	{
		name = a;
	}
	public void setGebjahr(int a) 
	{
		gebJahr= a;
	}
	public void setAlter() 
	{
		alter = 2025-gebJahr;
	}
	public String getName()
	{
		return name;
	}
	public int getGebjahr() 
	{
		return gebJahr;
	}
	public int getAlter() 
	{
		return alter;
	}
}
