package LogicAndObjects.APIWorkers.DMA.Posts;

import LogicAndObjects.APIWorkers.DMA.Users;
import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;
import java.util.HashMap;

public class Posts {
    private int id;
    private String name;
    private String text;
    private ArrayList<String> images;
    private ArrayList<String> files;
    private String time;
    @SerializedName("post_type")
    private String postType;
    @SerializedName("download_count")
    private long downloadCount;
    @SerializedName("like_count")
    private long likeCount;
    private ArrayList<Users> authors;
    private ArrayList<Posts> dependencies;
    @SerializedName("dependency_descriptions")
    private HashMap<String, String> dependencyDescriptions;
    @SerializedName("file_names")
    private ArrayList<String> fileNames;
    @SerializedName("file_sizes")
    private ArrayList<Long> fileSizes;
    @SerializedName("private")
    private Boolean isPrivate;
    @SerializedName("explicit")
    private Boolean isExplicit;
    @SerializedName("explicit_reason")
    private String explicitReason;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public ArrayList<String> getImages() {
        return images;
    }

    public void setImages(ArrayList<String> images) {
        this.images = images;
    }

    public ArrayList<String> getFiles() {
        return files;
    }

    public void setFiles(ArrayList<String> files) {
        this.files = files;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getPostType() {
        return postType;
    }

    public void setPostType(String postType) {
        this.postType = postType;
    }

    public long getDownloadCount() {
        return downloadCount;
    }

    public void setDownloadCount(long downloadCount) {
        this.downloadCount = downloadCount;
    }

    public long getLikeCount() {
        return likeCount;
    }

    public void setLikeCount(long likeCount) {
        this.likeCount = likeCount;
    }

    public ArrayList<Users> getAuthors() {
        return authors;
    }

    public void setAuthors(ArrayList<Users> authors) {
        this.authors = authors;
    }

    public ArrayList<Posts> getDependencies() {
        return dependencies;
    }

    public void setDependencies(ArrayList<Posts> dependencies) {
        this.dependencies = dependencies;
    }

    public HashMap<String, String> getDependencyDescriptions() {
        return dependencyDescriptions;
    }

    public void setDependencyDescriptions(HashMap<String, String> dependencyDescriptions) {
        this.dependencyDescriptions = dependencyDescriptions;
    }

    public ArrayList<String> getFileNames() {
        return fileNames;
    }

    public void setFileNames(ArrayList<String> fileNames) {
        this.fileNames = fileNames;
    }

    public ArrayList<Long> getFileSizes() {
        return fileSizes;
    }

    public void setFileSizes(ArrayList<Long> fileSizes) {
        this.fileSizes = fileSizes;
    }

    public Boolean getPrivate() {
        return isPrivate;
    }

    public void setPrivate(Boolean aPrivate) {
        isPrivate = aPrivate;
    }

    public Boolean getExplicit() {
        return isExplicit;
    }

    public void setExplicit(Boolean explicit) {
        isExplicit = explicit;
    }

    public String getExplicitReason() {
        return explicitReason;
    }

    public void setExplicitReason(String explicitReason) {
        this.explicitReason = explicitReason;
    }

    @Override
    public String toString() {
        return "Posts{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", text='" + text + '\'' +
                ", images=" + images +
                ", files=" + files +
                ", time='" + time + '\'' +
                ", postType='" + postType + '\'' +
                ", downloadCount=" + downloadCount +
                ", likeCount=" + likeCount +
                ", authors=" + authors +
                ", dependencies=" + dependencies +
                ", dependencyDescriptions=" + dependencyDescriptions +
                ", fileNames=" + fileNames +
                ", fileSizes=" + fileSizes +
                ", isPrivate=" + isPrivate +
                ", isExplicit=" + isExplicit +
                ", explicitReason='" + explicitReason + '\'' +
                '}';
    }
}
