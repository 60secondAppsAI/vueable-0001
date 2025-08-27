import http from "../http-common"; 

class VideoService {
  getAllVideos(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/video/videos`, searchDTO);
  }
 

  get(videoId) {
    return this.getRequest(`/video/${videoId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/video?field=${matchData}`, null);
  }

  addVideo(data) {
    return http.post("/video/addVideo", data);
  }

  update(data) {
  	return http.post("/video/updateVideo", data);
  }
  
  uploadImage(data,videoId) {
  	return http.postForm("/video/uploadImage/"+videoId, data);
  }




	postRequest(url, data) {
		return http.post(url, data);
      };

	getRequest(url, params) {
        return http.get(url, {
        	params: params
        });
    };

}

export default new VideoService();
