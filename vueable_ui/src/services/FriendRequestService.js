import http from "../http-common"; 

class FriendRequestService {
  getAllFriendRequests(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/friendRequest/friendRequests`, searchDTO);
  }
 

  get(friendRequestId) {
    return this.getRequest(`/friendRequest/${friendRequestId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/friendRequest?field=${matchData}`, null);
  }

  addFriendRequest(data) {
    return http.post("/friendRequest/addFriendRequest", data);
  }

  update(data) {
  	return http.post("/friendRequest/updateFriendRequest", data);
  }
  
  uploadImage(data,friendRequestId) {
  	return http.postForm("/friendRequest/uploadImage/"+friendRequestId, data);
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

export default new FriendRequestService();
