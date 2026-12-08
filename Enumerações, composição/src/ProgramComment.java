import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Scanner;

import entities.Comment;
import entities.Post;

public class ProgramComment {

	public static void main(String[] args) throws ParseException {
		
		Scanner sc = new Scanner(System.in);
		
		SimpleDateFormat sdf = new SimpleDateFormat("dd/mm/yyyy HH:mm:ss");
		
		Comment c1 = new Comment("Have a nice trip!! \n");
		Comment c2 = new Comment("Wow that´s awesome!");
		
		Post p1 = new Post(sdf.parse("21/10/2016 15:05:26"), "Traveling to New Zealand", "I´m going to visit this worderful country", 12);
		
		p1.addComment(c1);
		p1.addComment(c2);
		

		
		Post p2 = new Post(sdf.parse("02/11/2020 15:35:29"), "Good nigh't", "Be yourself", 9);
		
		System.out.println(p1);
		System.out.println(" ");
		System.out.println(p1);

	}

}
