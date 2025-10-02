package com.sajjad.API9_DTOMapper;

import java.util.List;

public class PageResponse<T> {

    private List<T> content;
    private int page;
    private int size;
    private long totalElements;
    private int totalpages;
    private boolean first;
    private boolean last;
    private int numberofelements;

    public PageResponse() {

    }

    public PageResponse(List<T> content, int page, int size, long totalElements,
            int totalpages, boolean first, boolean last, int numberofelements) {

        this.content = content;
        this.page = page;
        this.size = size;
        this.totalElements = totalElements;
        this.totalpages = totalpages;
        this.first = first;
        this.last = last;
        this.numberofelements = numberofelements;

    }

    public List<T> getContect() {
        return content;
    }

    public int getPage() {
        return page;
    }

    public int getSize() {
        return size;
    }

    public long getTotalElements() {
        return totalElements;
    }

    public int getTotalPages() {
        return totalpages;
    }

    public boolean isFirst() {
        return first;
    }

    public boolean islast() {
        return last;
    }

    public int getNumberOfElements() {
        return numberofelements;
    }

    public void setContent(List<T> content) {
        this.content = content;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public void setTotalElements(long totalElements) {
        this.totalElements = totalElements;
    }

    public void settotalPages(int totalpages) {
        this.totalpages = totalpages;
    }

    public void setFirst(boolean first) {
        this.first = first;
    }

    public void setLAst(boolean last) {
        this.last = last;
    }

    public void setNumberOfElements(int numberofelements) {
        this.numberofelements = numberofelements;
    }
}
