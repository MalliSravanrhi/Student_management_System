package collection_framework;

public class Restorant 
{
			private String name;
			private String location;
			private double ratings;
			private String restorantType;
			@Override
			public String toString() {
				return "Restorant [name=" + name + ", location=" + location + ", ratings=" + ratings + ", restorantType="
						+ restorantType + "]\n";
			}
			public Restorant(String name, String location, double ratings, String restorantType) {
				this.name = name;
				this.location = location;
				this.ratings = ratings;
				this.restorantType = restorantType;
			}
			public double getRatings() {
				return ratings;
			}
			public void setRatings(double ratings) {
				this.ratings = ratings;
			}
			public String getRestorantType() {
				return restorantType;
			}
			public void setRestorantType(String restorantType) {
				this.restorantType = restorantType;
			}
			public String getName() {
				return name;
			}
			public String getLocation() {
				return location;
			}
			
		

	}


