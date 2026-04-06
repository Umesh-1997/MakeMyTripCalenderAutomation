package com.makemytrip;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;

public class DemoDateLearning {

	public static void main(String[] args) {
		
		LocalDate date = LocalDate.now();
		date = date.plusDays(10);
		
		System.out.println(date.getDayOfMonth());
		System.out.println(date.getMonth());
		System.out.println(date.getYear());

	}

}
