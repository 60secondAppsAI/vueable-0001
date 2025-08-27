<template> 


    <div>
        <div class="row card-container">
            <div class="col profile-card" v-for="profile in profiles" :key="profile.profileId">
                <div class="profile-info">
                
                         <div class="profile-image">
                            <img :src="require('@/assets/a01.png')" alt="Profile image" class="profile-img" />
                        </div>

        		<div class="profile-name"><a :href="'#profile/' +  profile.profileId"  target="_blank" class="profile-link">{{ profile.bio }}</a></div>
		  	        		<div class="profile-detail">{{ profile.profilePicture }}</div>
	        		<div class="profile-detail">{{ profile.location }}</div>
	  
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
        profiles: Array,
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

.profile-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.profile-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.profile-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.profile-info {
    margin-top: 0px;
}

.profile-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.profile-details p {
    margin-top: 0px;
    text-align: left;
}

.profile-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.profile-image {
	height: 200px;

}

.profile-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
