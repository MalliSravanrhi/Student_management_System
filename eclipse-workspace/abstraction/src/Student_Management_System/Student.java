package Student_Management_System;

import java.util.NoSuchElementException;

public class Student {
	
        private Integer id;
		Long mobile_number;
		private String name;
		private Integer age;
		private String degree;
		private String stream;
		
		public Student(Integer id, Long mobile_number, String name, Integer age, String degree, String stream) {
			this.id = id;
			this.mobile_number = mobile_number;
			this.name = name;
			this.age = age;
			this.degree = degree;
			this.stream = stream;
			
		}
		
		
		}


		@Override
		public String toString() {
			return "Student [id=" + id + ", mobile_number=" + mobile_number + ", name=" + name + ", age=" + age
					+ ", degree=" + degree + ", stream=" + stream + "]";
		}

		
		
		

	}


