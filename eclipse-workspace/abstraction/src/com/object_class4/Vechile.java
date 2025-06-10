package com.object_class4;

public class Vechile {
	String vechiletype;
	String vechilename;
	int vechileprice;
	String enginetype;
	
	public Vechile(String vechiletype,String vechilename, int vechileprice, String enginetype)
	{
		this.vechiletype = vechiletype;
		this.vechilename = vechilename;
		this.vechileprice = vechileprice;
		this.enginetype = enginetype;
	}
	@Override
	public String toString()
	{
		return this.vechiletype+" "+this.vechilename+" "+this.vechileprice+" "+this.enginetype;
	}
	@Override
	public boolean equals(Object obj)
	{
		Vechile v = (Vechile) obj;
		return this.vechiletype.equals(v.vechiletype) && this.vechilename.equals(v.vechilename) &&
				this.vechileprice==v.vechileprice && this.enginetype.equals(v.enginetype) ;
	}
	@Override
	public int hashCode()
	{
		return this.vechiletype.hashCode()+this.vechilename.hashCode()+this.enginetype.hashCode()
		+this.vechileprice;
	}

}
