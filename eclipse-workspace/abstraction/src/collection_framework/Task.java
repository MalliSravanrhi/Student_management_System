package collection_framework;

import java.time.LocalDate;
import java.time.LocalTime;

public class Task 
{
	    private String taskName;
		private String taskTime;
		private String taskDate;
		private String taskDueTime;
		private String taskDueDate;
		LocalTime time=LocalTime.now();
		LocalDate date=LocalDate.now();
		public Task(String taskName, String taskDueTime, String taskDueDate) {
			this.taskName = taskName;
			this.taskDueTime = taskDueTime;
			this.taskDueDate = taskDueDate;
			this.taskDate=date+"";
			this.taskTime=time.getHour()+":"+time.getMinute();
		}
		@Override
		public String toString() {
			return "Task [taskName=" + taskName + ", taskTime=" + taskTime + ", taskDate=" + taskDate + ", taskDueTime="
					+ taskDueTime + ", taskDueDate=" + taskDueDate + "]\n";
		}
		public String getTaskName() {
			return taskName;
		}
		public void setTaskName(String taskName) {
			this.taskName = taskName;
		}
		public String getTaskDueTime() {
			return taskDueTime;
		}
		public void setTaskDueTime(String taskDueTime) {
			this.taskDueTime = taskDueTime;
		}
		public String getTaskDueDate() {
			return taskDueDate;
		}
		public void setTaskDueDate(String taskDueDate) {
			this.taskDueDate = taskDueDate;
		}
		public String getTaskTime() {
			return taskTime;
		}
		public String getTaskDate() {
			return taskDate;
		}
		
	}


