//2. Scenario: You are developing a music player. Users can add songs at the beginning, remove songs from the end, and navigate through songs.
//Question: Which collection is suitable?


package com.java.CollectionsAssignments;

import java.util.LinkedList;

public class MusicPlayer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<String> songs = new LinkedList<>();
		
		songs.add("Song A");
		songs.add("Song B");
		songs.add("Song C");
		
		System.out.println("Playlist : " + songs);
		
		songs.addFirst("New song");
		
		System.out.println("Playlist : " + songs);
		
		songs.removeLast();
			
	}

}
