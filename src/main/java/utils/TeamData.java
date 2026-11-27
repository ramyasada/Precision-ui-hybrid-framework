
package utils;

import java.util.LinkedHashMap;
import java.util.Map;

public class TeamData {

    public static Map<String,String[]> getTeamDetails() {

        Map<String,String[]> teams=new LinkedHashMap<>();

        teams.put("Chennai Super Kings",
                new String[]{"2010","2011","2018","2021","2023"});

        teams.put("Delhi Capitals",
                new String[]{});

        teams.put("Gujarat Titans",
                new String[]{"2022"});

        teams.put("Kolkata Knight Riders",
                new String[]{"2012","2014","2024"});

        teams.put("Lucknow Super Giants",
                new String[]{});

        teams.put("Mumbai Indians",
                new String[]{"2013","2015","2017","2019","2020"});

        teams.put("Punjab Kings",
                new String[]{});

        teams.put("Rajasthan Royals",
                new String[]{"2008"});

        teams.put("Royal Challengers Bengaluru",
                new String[]{"2025"});

        teams.put("Sunrisers Hyderabad",
                new String[]{"2016"});

        return teams;
    }
}
