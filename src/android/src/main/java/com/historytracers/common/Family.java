// SPDX-License-Identifier: GPL-3.0-or-later

package com.historytracers.common;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class Family {
    public String title;
    public String header;
    public List<String> sources;
    public List<String> scripts;
    public List<HTAudio> audio;
    public List<String> index;
    public List<String> license;

    @SerializedName("last_update")
    public List<String> lastUpdate;

    // Accepts a plain string or an array of strings, matching HTAuthors in Go.
    public JsonElement authors;
    public JsonElement reviewers;

    @SerializedName("documentsInfo")
    public List<String> documentsInfo;

    @SerializedName("periodOfTime")
    public List<String> periodOfTime;

    public List<HTMap> maps;

    @SerializedName("common")
    public List<HTText> commonText;

    public List<String> prerequisites;
    public String gedcom;
    public String csv;
    public int version;
    public boolean editing;

    @SerializedName("type")
    public String type;

    public List<FamilyBody> families;

    @SerializedName("exercise_v2")
    public List<HTExercise> exercises;

    @SerializedName("game_v2")
    public List<HTGameDesc> gameV2;

    @SerializedName("date_time")
    public List<HTDate> dateTime;
}
