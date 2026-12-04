package application;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;


public class Aula118 {

	public static void main(String[] args) {
		
		DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		LocalDate d01 = LocalDate.now();
		LocalDateTime d02 = LocalDateTime.now();
		Instant d03 = Instant.now();
		
		LocalDate d04 = LocalDate.parse("2002-07-20");
		
		System.out.println(d01);
		System.out.println(d02);
		System.out.println(d03);
		System.out.println(d04.format(fmt1));
		
		System.out.println("Day of Month: " + d04.getDayOfMonth());
		System.out.println("Month of Year: " + d01.getMonth());
		
		// data conforme o sistema
		LocalDate r1 = LocalDate.ofInstant(d03, ZoneId.systemDefault());
		LocalDate r2 = LocalDate.ofInstant(d03, ZoneId.of("Portugal"));
		
		LocalDateTime r3 = LocalDateTime.ofInstant(d03, ZoneId.systemDefault());
		
		System.out.println(r1);
		System.out.println(" ");
		System.out.println(r2);
		
		System.out.println(" ");
		System.out.println(r3);
		
		//Datas com dias a mais ou menos
		
		LocalDate pastWeekLocalDate = d04.minusDays(7);
		LocalDateTime nextWeekLocalDateTime = d02.plusDays(7);
		System.out.println(" past");
		System.out.println(pastWeekLocalDate);
		System.out.println(" next");
		System.out.println(nextWeekLocalDateTime);

		
		
		
		

	}

}
