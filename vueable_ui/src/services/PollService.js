import http from "../http-common"; 

class PollService {
  getAllPolls(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/poll/polls`, searchDTO);
  }
 

  get(pollId) {
    return this.getRequest(`/poll/${pollId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/poll?field=${matchData}`, null);
  }

  addPoll(data) {
    return http.post("/poll/addPoll", data);
  }

  update(data) {
  	return http.post("/poll/updatePoll", data);
  }
  
  uploadImage(data,pollId) {
  	return http.postForm("/poll/uploadImage/"+pollId, data);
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

export default new PollService();
