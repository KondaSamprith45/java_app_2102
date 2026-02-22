package com.codegnan.java_app_2102;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class MainProgram {
	public static void main(String[] args) {
		/*long milliSeconds=1771650718331L;
		GregorianCalendar gregorianCalendar= new GregorianCalendar();
		gregorianCalendar.setTimeInMillis(milliSeconds);*/
		
		
		
		GregorianCalendar gregorianCalendar= new GregorianCalendar(22,03,2025);
		GregorianCalendar gregorianCalendar1= new GregorianCalendar(23,03,2025);
		
		 boolean isTrue=gregorianCalendar.equals(gregorianCalendar1);		
		int dd=gregorianCalendar.get(Calendar.DATE);
		int mm=gregorianCalendar.get(Calendar.MONTH);
		mm++;
		int yyyy=gregorianCalendar.get(Calendar.YEAR);
		
		int hr =gregorianCalendar.get(Calendar.HOUR);
		int min =gregorianCalendar.get(Calendar.MINUTE);
		int sec =gregorianCalendar.get(Calendar.SECOND);
		int amPm =gregorianCalendar.get(Calendar.AM_PM);
		
		
		System.out.println("todays date is : "+dd+ "/" +mm +"/" +yyyy );
		System.out.println("current time is : "+hr+ ":"+min+ ":" +sec+ "" +amPm);
		
		/*GregorianCalendar gregorianCalendar2=new GregorianCalendar();
		long milliSeconds=gregorianCalendar2.getTimeInMillis();
		System.out.println(milliSeconds);*/
		
		
	}

}
