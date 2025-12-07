package me.toprakates.core.models;

import java.util.ArrayList;

public class TeamData {

    public String leader; // UUID string
    public ArrayList<String> members = new ArrayList<>(); // UUID list
    public ArrayList<String> invites = new ArrayList<>(); // UUID list
}
