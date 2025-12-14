package com.example.cis_183_final_project;

import android.content.Context;
import java.io.Serializable;
import java.util.ArrayList;

public class User implements Serializable {
    private String username;
    private String password;
    private String osrsUsername;
    private ArrayList<Skills> userSkills;
    private ArrayList<BossDrops> userBossDrops;
    private ArrayList<User> friendsList;

    private static ArrayList<User> allUsers = new ArrayList<>();

    public User(String username, String password, String osrsUsername) {
        this.username = username;
        this.password = password;
        this.osrsUsername = osrsUsername;

        this.userSkills = new ArrayList<>();
        for (String skillName : Skills.SKILL_NAMES) {
            this.userSkills.add(new Skills(skillName, 1));
        }

        this.userBossDrops = new ArrayList<>();
        this.friendsList = new ArrayList<>();
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getOsrsUsername() {
        return osrsUsername;
    }

    public void setOsrsUsername(String osrsUsername) {
        this.osrsUsername = osrsUsername;
    }

    public ArrayList<Skills> getUserSkills() {
        return userSkills;
    }

    public Skills getSkill(String skillName) {
        for (Skills skill : userSkills) {
            if (skill.getSkillName().equals(skillName)) {
                return skill;
            }
        }
        return null;
    }

    public void setSkillLevel(String skillName, int level) {
        for (Skills skill : userSkills) {
            if (skill.getSkillName().equals(skillName)) {
                skill.setSkillLevel(level);
                break;
            }
        }
    }

    public ArrayList<BossDrops> getUserBossDrops() {
        return userBossDrops;
    }

    public void addUserBossDrop(BossDrops drop) {
        if (!userBossDrops.contains(drop)) {
            userBossDrops.add(drop);
        }
    }

    public boolean hasBossDrop(String itemName) {
        for (BossDrops drop : userBossDrops) {
            if (drop.getItemName().equals(itemName)) {
                return true;
            }
        }
        return false;
    }

    public ArrayList<User> getFriendsList() {
        return friendsList;
    }

    public void addFriend(User friend) {
        if (!friendsList.contains(friend)) {
            friendsList.add(friend);
        }
    }

    public void removeFriend(User friend) {
        friendsList.remove(friend);
    }

    public static ArrayList<User> getAllUsers() {
        return allUsers;
    }

    public static void setAllUsers(ArrayList<User> users) {
        allUsers = users;
    }

    public static void addUser(User user) {
        allUsers.add(user);
    }

    public static void updateUser(User updatedUser) {
        if (updatedUser == null) {
            return;
        }
        for (int i = 0; i < allUsers.size(); i++) {
            if (allUsers.get(i).getUsername().equalsIgnoreCase(updatedUser.getUsername())) {
                allUsers.set(i, updatedUser);
                return;
            }
        }
    }

    public static boolean isUsernameTaken(String username) {
        for (User user : allUsers) {
            if (user.getUsername().equalsIgnoreCase(username)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isOsrsUsernameTaken(String osrsUsername) {
        for (User user : allUsers) {
            if (user.getOsrsUsername().equalsIgnoreCase(osrsUsername)) {
                return true;
            }
        }
        return false;
    }

    public static User findUser(String username, String password) {
        for (User user : allUsers) {
            if (user.getUsername().equalsIgnoreCase(username) && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", osrsUsername='" + osrsUsername + '\'' +
                '}';
    }
}
