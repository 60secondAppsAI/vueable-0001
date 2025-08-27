import http from "../http-common"; 

class LikeService {
  getAllLikes(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/like/likes`, searchDTO);
  }
 

  get(likeId) {
    return this.getRequest(`/like/${likeId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/like?field=${matchData}`, null);
  }

  addLike(data) {
    return http.post("/like/addLike", data);
  }

  update(data) {
  	return http.post("/like/updateLike", data);
  }
  
  uploadImage(data,likeId) {
  	return http.postForm("/like/uploadImage/"+likeId, data);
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

export default new LikeService();
