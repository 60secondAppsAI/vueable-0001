import http from "../http-common"; 

class OptionService {
  getAllOptions(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/option/options`, searchDTO);
  }
 

  get(optionId) {
    return this.getRequest(`/option/${optionId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/option?field=${matchData}`, null);
  }

  addOption(data) {
    return http.post("/option/addOption", data);
  }

  update(data) {
  	return http.post("/option/updateOption", data);
  }
  
  uploadImage(data,optionId) {
  	return http.postForm("/option/uploadImage/"+optionId, data);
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

export default new OptionService();
