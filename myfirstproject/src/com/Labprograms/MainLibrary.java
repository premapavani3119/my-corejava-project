package com.Labprograms;

class Item {
	private String Title;
	private int id;

// getters and setters

	public String getTitle() {
		return Title;
	}

	public void setTitle(String item) {
		this.Title = item;
	}

	public int getId() {
		return id;
	}
// constraructor
	public Item(String Title, int id) {
		super();
		this.Title = Title;
		setId(id);
		System.out.println("setId called with: " + id);
		}
	public void setId(int id) {
		if (id > 0) {
			this.id = id;
		} else {
			System.out.println("invalid id");
		}
	}

	void showdeatails() {
		System.out.println("Title : " + getTitle());
		System.out.println("id: " + getId());
	}
}

class Book extends Item {
	String author;

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public Book(String item, int id, String author) {
		super(item, id);
		this.author = author;
	}

	@Override
	void showdeatails() {
		super.showdeatails();
		System.out.println("the author: " + getAuthor());
	}
}

class Ebook extends Book {
	private double filesize;

	public double getFilesize() {
		return filesize;
	}

	public void setfilesize(double filesize) {
		if (filesize > 0 && filesize < 500) {
			this.filesize = filesize;
		} else {
			System.out.println("invalid filesize!!");
		}
	}

	public Ebook(String item, int id, String author, double filesize) {
		super(item, id, author);
		setfilesize(filesize);

	}

	@Override
	public void showdeatails() {
		super.showdeatails();
		System.out.println("File Size: " + filesize + " MB");
	}

}

public class MainLibrary {
	public static void main(String[] args) {
		Book b1 = new Book(" java", -101, "max");
		b1.showdeatails();
	
		System.out.println("------after id updated-----");
		b1.setId(90);
		b1.showdeatails();

System.out.println("------with invalid filesize------");
		Ebook b2 = new Ebook("python", 102, "pooji", 600);
		b2.showdeatails();

		System.out.println("----with valid filesize!!-------");
		b2.setfilesize(250);
		b2.showdeatails();
	}
}
