<template> 


    <div>
        <div class="row card-container">
            <div class="col friendRequest-card" v-for="friendRequest in friendRequests" :key="friendRequest.friendRequestId">
                <div class="friendRequest-info">
                
                         <div class="friendRequest-image">
                            <img :src="require('@/assets/a01.png')" alt="FriendRequest image" class="friendRequest-img" />
                        </div>

        		<div class="friendRequest-name"><a :href="'#friendRequest/' +  friendRequest.friendRequestId"  target="_blank" class="friendRequest-link">{{ friendRequest.requestDate }}</a></div>
		  	        		<div class="friendRequest-detail">{{ friendRequest.status }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        friendRequests: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.friendRequest-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.friendRequest-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.friendRequest-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.friendRequest-info {
    margin-top: 0px;
}

.friendRequest-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.friendRequest-details p {
    margin-top: 0px;
    text-align: left;
}

.friendRequest-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.friendRequest-image {
	height: 200px;

}

.friendRequest-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
