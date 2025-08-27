import http from "../http-common"; 

class PictureService {
  getAllPictures(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/picture/pictures`, searchDTO);
  }
 

  get(pictureId) {
    return this.getRequest(`/picture/${pictureId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/picture?field=${matchData}`, null);
  }

  addPicture(data) {
    return http.post("/picture/addPicture", data);
  }

  update(data) {
  	return http.post("/picture/updatePicture", data);
  }
  
  uploadImage(data,pictureId) {
  	return http.postForm("/picture/uploadImage/"+pictureId, data);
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

export default new PictureService();
