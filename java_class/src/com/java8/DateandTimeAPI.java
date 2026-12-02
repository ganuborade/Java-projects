package com.java8;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;

public class DateandTimeAPI 
{
	public static void main(String[] args) {
		LocalDate date=LocalDate.now();
		System.out.println(date.getDayOfMonth());
		System.out.println(date.getDayOfYear());
		System.out.println(date.getMonthValue());
		System.out.println(date.getYear());
		System.out.println(date.getDayOfWeek());
		
		LocalDate birthday=LocalDate.of(2027, 10, 8);
		Period p=Period.between(date,birthday );
		System.out.println(p.getDays()+" "+p.getMonths()+" "+p.getYears());
		
		
	}

}
