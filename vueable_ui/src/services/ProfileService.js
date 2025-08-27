import http from "../http-common"; 

class ProfileService {
  getAllProfiles(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/profile/profiles`, searchDTO);
  }
 

  get(profileId) {
    return this.getRequest(`/profile/${profileId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/profile?field=${matchData}`, null);
  }

  addProfile(data) {
    return http.post("/profile/addProfile", data);
  }

  update(data) {
  	return http.post("/profile/updateProfile", data);
  }
  
  uploadImage(data,profileId) {
  	return http.postForm("/profile/uploadImage/"+profileId, data);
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

export default new ProfileService();
