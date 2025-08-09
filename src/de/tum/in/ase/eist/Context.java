package de.tum.in.ase.eist;

import java.util.List;

public class Context {

    private SearchStrategy searchAlgorithm;

    private List<Chapter> book;

    public Context(SearchStrategy searchAlgorithm, List<Chapter> book) {
        this.searchAlgorithm = searchAlgorithm;
        this.book = book;
    }
    public Context(){}

    public SearchStrategy getSearchAlgorithm() {
        return searchAlgorithm;
    }

    public void setSearchAlgorithm(SearchStrategy searchAlgorithm) {
        this.searchAlgorithm = searchAlgorithm;
    }

    public List<Chapter> getBook() {
        return book;
    }

    public void setBook(List<Chapter> book) {
        this.book = book;
    }

    public boolean isChaptersSortedByName() {
        for (int i = 0; i < book.size() - 1; i++) {
            var j = i + 1;
            var x = book.get(i).getName().compareTo(book.get(j).getName());
            if (x > 0) {
                return false;
            }
        }return true;
    }

    public int search(String name){
        return searchAlgorithm.performSearch(this.book, name);
        }
    }




