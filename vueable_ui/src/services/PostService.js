import http from "../http-common"; 

class PostService {
  getAllPosts(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/post/posts`, searchDTO);
  }
 

  get(postId) {
    return this.getRequest(`/post/${postId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/post?field=${matchData}`, null);
  }

  addPost(data) {
    return http.post("/post/addPost", data);
  }

  update(data) {
  	return http.post("/post/updatePost", data);
  }
  
  uploadImage(data,postId) {
  	return http.postForm("/post/uploadImage/"+postId, data);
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

export default new PostService();
