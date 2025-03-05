package com.printbind.model;

public class DashBoardItem {

    private String title;
    private Long count;
    private Long currentWeek;
    private Long lastWeek;
    private Long yesterday;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Long getCount() {
        return count;
    }

    public void setCount(Long count) {
        this.count = count;
    }

    public Long getCurrentWeek() {
        return currentWeek;
    }

    public void setCurrentWeek(Long currentWeek) {
        this.currentWeek = currentWeek;
    }

    public Long getLastWeek() {
        return lastWeek;
    }

    public void setLastWeek(Long lastWeek) {
        this.lastWeek = lastWeek;
    }

    public Long getYesterday() {
        return yesterday;
    }

    public void setYesterday(Long yesterday) {
        this.yesterday = yesterday;
    }
}
