package pojoclasses;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserResponse {

    private int page;
    @JsonProperty("per_page")
    private int perPage;
    
    private int total;
    @JsonProperty("total_pages")
    private int totalPages;
    private List<GetUsers> data;

    public UserResponse() {
        // Default constructor is required for Jackson
    }

    public UserResponse(int page, int perPage, int total, int totalPages, List<GetUsers> data) {
        this.page = page;
        this.perPage = perPage;
        this.total = total;
        this.totalPages = totalPages;
        this.data = data;
    }

    public int getPage() {
        return page;
    }

    public int getPerPage() {
        return perPage;
    }

    public int getTotal() {
        return total;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public List<GetUsers> getData() {
        return data;
    }

    public void setData(List<GetUsers> data) {
        this.data = data;
    }
    public void setPage(int page) {
        this.page = page;
    }
    public void setPerPage(int perPage) {
        this.perPage = perPage;
    }
    public void setTotal(int total) {
        this.total = total;
    }
    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }
    
    
}
